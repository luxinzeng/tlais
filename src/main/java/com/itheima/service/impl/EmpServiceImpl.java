package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.DeptMapper;
import com.itheima.mapper.EmpExprMapper;
import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.*;
import com.itheima.service.EmpService;
import com.itheima.utils.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Slf4j
@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    EmpMapper empMapper;

    @Autowired
    EmpExprMapper empExprMapper;

    @Autowired
    DeptMapper deptMapper;
    /*
    * 查询员工列表
    * */
//    @Override
//    public List<Emp> findAll() {
//        return empMapper.findAll();
//    }

    /**
     * 分页查询
     *
     * @param page     页码
     * @param pageSize 页面规模
     * @return
     */
//    @Override
//    public PageResult<Emp> page(Integer page, Integer pageSize) {
//        //调用Mapper接口，查询总记录数
//        Long total = empMapper.count();
//        //调用Mapper接口，查询结果列表
//        Integer start = (page - 1)*pageSize;
//        List<Emp> rows = empMapper.list(start,pageSize);
//        //封装结果
//        PageResult<Emp> pageResult = new PageResult<>();
//        pageResult.setTotal(total);
//        pageResult.setRows(rows);
//        return pageResult;
//    }

    /**
     * 添加员工
     *
     * @param emp 员工实体类
     */
    @Transactional//事务管理
    @Override
    public void insertEmp(Emp emp) {
        //在员工数据库添加数据
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.insertEmp(emp);
        //在员工经历库中添加数据
        List<EmpExpr> empExpr = emp.getExprList();
        //检查经历是否为空
        if(!CollectionUtils.isEmpty(empExpr)){
            //遍历集合
            empExpr.forEach(empExpr1 -> {
                empExpr1.setEmpId(emp.getId());
            });
            empExprMapper.insertExprBatch(empExpr);
        }
    }

    /**
     * 分页查询
     * @param empQueryParam 为分页查询员工数据实体类
     * @return
     */
    @Override
    public PageResult<Emp> page(EmpQueryParam empQueryParam) {
        //设置分页参数
        //startPage(2, 10) 把「第 2 页，每页 10 条」放进 ThreadLocal。
        // 可以先把 ThreadLocal 理解为当前线程可以读写的一处存储。
        PageHelper.startPage(empQueryParam.getPage(),empQueryParam.getPageSize());
        //执行查询
        //紧接着调用 empMapper.list(...)。MyBatis 准备执行 SQL 时，
        // 你项目里注册的 PageInterceptor 在同一个线程上读到分页参数。
        List<Emp> empList = empMapper.list(empQueryParam);

        //解析结果并封装
        Page<Emp> p = (Page<Emp>) empList;
        return new PageResult<>(p.getTotal(),empList);
    }

    /**
     * 删除多个员工
     *
     * @param ids 删除员工ids
     */
    //运行时异常回滚
    @Transactional(rollbackFor ={Exception.class})
    @Override
    public void deleteByEmpIds(List<Integer> ids) {
        //根据员工id，删除表中员工数据
        empMapper.deleteByEmpIds(ids);
        //根据员工id，删除员工经历表数据
        empExprMapper.deleteByEmpIds(ids);
    }

    /**
     * 查询单条员工数据
     *
     * @param id 员工ID
     * @return 员工实体类
     */
    @Override
    public Emp getById(Integer id) {
        //根据id去查Emp数据库中员工数据
        Emp emp = empMapper.getById(id);
        //根据员工数据中的dept_id,查询部门数据库数据
//        String dept = deptMapper.getByDeptId(emp.getDeptId());
//        emp.setDeptName(dept);
        //根据员工id去查询emp_expr表中的数据
//        List<EmpExpr> empExprs = empExprMapper.getByExprId(id);
//        emp.setExprList(empExprs);
        return emp;
    }

    /**
     * 修改员工数据
     *
     * @param emp 员工实体类
     */
    @Override
    @Transactional
    public void updateById(Emp emp) {
        //修改员工数据库数据
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateById(emp);
        //修改员工经历表数据
        //先根据员工id删除原来的工作经历
        empExprMapper.deleteByEmpIds(Arrays.asList(emp.getId()));
        //再添加这个员工新的工作经历
        List<EmpExpr> empExprs = emp.getExprList();
        if(!CollectionUtils.isEmpty(empExprs)){
            empExprs.forEach(empExpr -> empExpr.setEmpId(emp.getId()));
            empExprMapper.insertExprBatch(empExprs);
        }

    }

    /**
     * 查询登录信息
     *
     * @param emp
     * @return
     */
    @Override
    public LoginInfo log(Emp emp) {
        //根据用户名和用户密码查询数据库，并返回
        Emp e = empMapper.selectByUsernameAndPassword(emp);
        //如果存在，组装用户信息
        if(e != null){
            log.info("登录成功，员工信息：{}",e);
            Map<String, Object> claims = new HashMap<>();
            claims.put("id",e.getId());
            claims.put("username",e.getUsername());
            String jwt = JwtUtils.generateJwt(claims);
            return new LoginInfo(e.getId(),e.getUsername(),e.getName(),jwt);
        }
        //不存在则返回null
        return null;
    }
}

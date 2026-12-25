package com.itheima.service;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import com.itheima.pojo.LoginInfo;
import com.itheima.pojo.PageResult;

import java.time.LocalDate;
import java.util.List;

public interface EmpService {

//    List<Emp> findAll();

    /**
     * 分页查询
     * @param empQueryParam 为分页查询员工数据实体类
     * @return
     */
    PageResult<Emp> page(EmpQueryParam empQueryParam);

    /**
     * 添加员工
     * @param emp 员工实体类
     */
    void insertEmp(Emp emp);

    /**
     * 删除多个员工
     * @param ids 删除员工ids
     */
    void deleteByEmpIds(List<Integer> ids);

    /**
     * 查询单条员工数据
     * @param id 员工ID
     * @return 员工实体类
     */
    Emp getById(Integer id);

    /**
     * 修改员工数据
     * @param emp 员工实体类
     */
    void updateById(Emp emp);

    /**
     * 查询登录信息
     * @param emp
     * @return
     */
    LoginInfo log(Emp emp);
}

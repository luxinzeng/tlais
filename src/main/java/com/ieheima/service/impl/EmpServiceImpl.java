package com.ieheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.ieheima.mapper.EmpMapper;
import com.ieheima.pojo.Emp;
import com.ieheima.pojo.PageResult;
import com.ieheima.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    EmpMapper empMapper;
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
     * 基于pagehelper分页查询
     *
     * @param page     页码
     * @param pageSize 页面规模
     * @return
     */
    @Override
    public PageResult<Emp> page(Integer page, Integer pageSize) {
        //设置分页参数
        PageHelper.startPage(page,pageSize);
        //执行查询
        List<Emp> empList = empMapper.list();

        //解析结果并封装
        Page<Emp> p = (Page<Emp>) empList;
        return new PageResult<>(p.getTotal(),empList);
    }
}

package com.itheima.mapper;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/*
* 员工工作经历
* */
@Mapper
public interface EmpExprMapper {
    void insertExprBatch(Emp emp);

    void deleteByEmpIds(List<Integer> ids);

//    List<EmpExpr> getByExprId(Integer id);
}

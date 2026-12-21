package com.itheima.mapper;

import com.itheima.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/*
* 员工工作经历
* */
@Mapper
public interface EmpExprMapper {
    void insertExprBatch(@Param("exprList") List<EmpExpr> exprList);

    void deleteByEmpIds(List<Integer> ids);

//    void updateByEmpId(List<EmpExpr> empExprs);

//    List<EmpExpr> getByExprId(Integer id);
}

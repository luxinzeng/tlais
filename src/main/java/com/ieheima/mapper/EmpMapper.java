package com.ieheima.mapper;

import com.ieheima.pojo.Emp;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Service;

import java.util.List;

/*
* 员工信息
* */
@Mapper
public interface EmpMapper {
//    @Service("SELECT e.* ,d.name FROM emp e left join dept d on e.dept_id = d.id limit 10,5")
//    List<Emp> findAll();

    /*
    * 查询总记录
    * */
//    @Select("select count(*) from emp e left join dept d on e.dept_id = d.id")
//    public long count();

    /*
    * 分页查询
    * */
//    @Select("SELECT e.* ,d.name deptName FROM emp e left join dept d on e.dept_id = d.id " +
//            "order by e.update_time desc " +
//            "limit #{start},#{pageSize}")
//    public List<Emp> list(Integer start, Integer pageSize);

    /*
     * 分页查询
     * */
    @Select("SELECT e.* ,d.name deptName FROM emp e left join dept d on e.dept_id = d.id " +
            "order by e.update_time desc, e.id desc")
    public List<Emp> list();
}

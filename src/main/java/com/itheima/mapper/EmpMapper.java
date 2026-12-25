package com.itheima.mapper;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpJobData;
import com.itheima.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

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
     * 条件分页查询查询
     * */
//    @Select("SELECT e.* ,d.name deptName FROM emp e left join dept d on e.dept_id = d.id " +
//            "order by e.update_time desc, e.id desc")
    List<Emp> list(EmpQueryParam empQueryParam);

    void insertEmp(Emp emp);


    void deleteByEmpIds(List<Integer> ids);

    Emp getById(Integer id);

    void updateById(Emp emp);

    /**
     * 统计员工职位以及人数
     */
    List<Map<String,Object>> countEmpJobData();

    /**
     *优化查询方式，使用更加受欢迎的方式实现
     * @return
     */
    List<EmpJobData> seleteJobData();

    List<Map<String, Object>> countEmpGenderData();
}

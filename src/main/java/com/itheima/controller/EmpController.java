package com.itheima.controller;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import com.itheima.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;


/*
* 员工管理的Controller
* */
@Slf4j
@RequestMapping("/emps")
@RestController
public class EmpController {

    @Autowired
    EmpService empService;

    /*
    * 分页查询
    * */
    @GetMapping()
    public Result page(EmpQueryParam empQueryParam){
        log.info("分页查询员工数据:{}", empQueryParam);
        PageResult<Emp> pageResult = empService.page(empQueryParam);
        return Result.success(pageResult);
    }

//    @GetMapping()
//    public Result list(){
//        log.info("查询全部员工数据");
//        List<Emp> emptList = empService.findAll();
//        return Result.success(emptList);
//    }

    @DeleteMapping()
    public Result deleteByEmpId(@RequestParam List<Integer> ids){
        log.info("删除员工数据:{}", ids);
        //empService.deleteByEmpId(id);
        return Result.success();
    }

    @PostMapping()
    public Result insertEmp(@RequestBody Emp Emp){
        log.info("插入员工数据:{}", Emp);
        //empService.insertEmptId(Emp);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        log.info("查询单条员工数据:{}", id);
        //Emp emp = empService.getById(id);
        //补充
        return Result.success();
    }

    @PutMapping()
    public Result updateEmp(@RequestBody Emp emp){
        log.info("插入员工数据:{}");
        //empService.updateById(emp);
        return Result.success();
    }

}

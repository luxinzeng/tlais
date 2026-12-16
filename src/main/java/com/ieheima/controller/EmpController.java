package com.ieheima.controller;

import com.ieheima.pojo.Emp;
import com.ieheima.pojo.PageResult;
import com.ieheima.pojo.Result;
import com.ieheima.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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
    public Result page(@RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer pageSize){
        log.info("分页查询：{},{}",page,pageSize);
        PageResult<Emp> pageResult = empService.page(page,pageSize);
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

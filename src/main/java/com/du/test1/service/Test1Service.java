package com.du.test1.service;

import com.du.test1.domain.Test1;
import com.du.test1.mapper.Test1Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class Test1Service {
    private final Test1Mapper test1Mapper;
    public List<Test1> selectAllTest1() {return test1Mapper.selectAllTest1();}
    public Test1 findTest1ById(Long id) {return test1Mapper.findTest1ById(id);}
    public void insertTest1(Test1 test1) {test1Mapper.insertTest1(test1);}
    public void updateTest1(Test1 test1) {test1Mapper.updateTest1(test1);}
    public void deleteTest1(Long id) {test1Mapper.deleteTest1(id);}
    public void incrementViewCount(Long id) {test1Mapper.updateViewCount(id);}
}

package com.du.test1.mapper;

import com.du.test1.domain.Test1;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface Test1Mapper {
    List<Test1> selectAllTest1();
    Test1 findTest1ById(Long id);
    void insertTest1(Test1 test1);
    void updateTest1(Test1 test1);
    void deleteTest1(Long id);
    void updateViewCount(Long id);
}

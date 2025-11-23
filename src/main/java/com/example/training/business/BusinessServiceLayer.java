package com.example.training.business;

import com.example.training.data.DataServiceLayer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class BusinessServiceLayer {
    @Autowired
    private DataServiceLayer dataServiceLayer;
    public long calculateSum()
    {
        List<Integer> listData= dataServiceLayer.getData();
        return listData.stream().reduce(Integer::sum).get();
    }
}

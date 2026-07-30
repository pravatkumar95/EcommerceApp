package com.pks.service.impl;

import com.pks.service.InventoryService;
import lombok.extern.slf4j.Slf4j;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;



@Service
@Slf4j
public class InventoryServiceImpl implements InventoryService {


    @Override
    public boolean getInventory(Integer id) {

        log.info("id is{}",id);

        log.info("id is{}",id);

        return true;
    }
}

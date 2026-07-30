package com.pks.controller;
import com.pks.service.InventoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/inventory")
@Slf4j
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/getInventory/{id}")
    public ResponseEntity<String> getInventoryDetails(@PathVariable Integer id ){

        log.info("id is{}",id);

        boolean isPresent= inventoryService.getInventory(id);
        String stock=null;

        if(isPresent){
            stock="present";
        }else{
            stock="not present";
        }
        log.info("id is{}",id);
         return   new ResponseEntity<String>(stock, HttpStatus.OK);
    }
}

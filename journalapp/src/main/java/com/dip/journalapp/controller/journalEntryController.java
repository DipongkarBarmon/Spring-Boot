package com.dip.journalapp.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dip.journalapp.controller.entity.journalEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController
@RequestMapping("/journal")
public class journalEntryController {
     
    private Map<Long, journalEntity> journalentitris = new HashMap<>();
     

    @GetMapping 
    public List < journalEntity > getAll(){

        return new ArrayList<>(journalentitris.values());
    }

    @PostMapping
    public boolean createEntry(@RequestBody journalEntity myEntity){
       journalentitris.put(myEntity.getId(), myEntity);
       return true;
    }
    
    @GetMapping("/id/{myid}")
    public journalEntity getElementById(@PathVariable Long myid){
        return journalentitris.get(myid);
    }

    @DeleteMapping("/id/{myid}")
    public journalEntity DeleteElementById(@PathVariable Long myid){
         return journalentitris.remove(myid);
    }
    
    @PutMapping("/id/{id}")
     public journalEntity updateElementById(@PathVariable Long id,@RequestBody journalEntity myEntity){
        return journalentitris.put(id,myEntity);
     }

}

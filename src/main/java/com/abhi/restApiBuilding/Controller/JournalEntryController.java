package com.abhi.restApiBuilding.Controller;

import com.abhi.restApiBuilding.entitiy.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    private Map<Long, JournalEntry> journalEntries = new HashMap<>();

    @GetMapping("/getAll")
    public List<JournalEntry> getAll(){
        return new ArrayList<>(journalEntries.values());
    }

    @PostMapping("/add")
    public boolean createEntries(@RequestBody JournalEntry myEntry){
          journalEntries.put(myEntry.getId(),myEntry);
          return true;
    }

    @GetMapping("/getOne/{id}")
    public JournalEntry getOne(@PathVariable Long id){
          return journalEntries.get(id);
    }

    @DeleteMapping("/delete/{id}")
    public boolean delete(@PathVariable Long id){
        journalEntries.remove(id);
        return true;
    }

    @PutMapping("update/{id}")
    public boolean update(@PathVariable Long id , @RequestBody JournalEntry myEntry){
        journalEntries.put(id,myEntry);
        return true;
    }


}

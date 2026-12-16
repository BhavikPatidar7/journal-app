package journalapp.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import journalapp.dto.JournalEntryDto;
import journalapp.entity.JournalEntry;
import journalapp.services.JournalEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("journal")
@Tag(name = "Journal Entries")
public class JournalEntryController {

    @Autowired
    public JournalEntryService journalEntryService;


    @GetMapping("/getAll")
    @Operation(summary = "Get All Your Journal Entries")
    public ResponseEntity<List<JournalEntry>> getAll() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String name = authentication.getName();
        return  journalEntryService.getAll(name);
    }

    @PostMapping("/create")
    @Operation(summary = "Create Your Journal Entry")
    public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntryDto entryData) {
        JournalEntry entry = new JournalEntry();
        entry.setTitle(entryData.getTitle());
        entry.setContent(entryData.getContent());
        if(entryData.getSentiment()!=null){
            entry.setSentiment(entryData.getSentiment());
        }
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String name = authentication.getName();
        return journalEntryService.createEntry(entry, name);
    }

    @GetMapping("id/{journalEntryId}")
    @Operation(summary = "Gey Your Journal Entry By Id")
    public ResponseEntity<?> getById(@PathVariable String journalEntryId) {
        ObjectId id = new ObjectId(journalEntryId);
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String user = authentication.getName();
//        ResponseEntity<JournalEntry> journalEntry =  journalEntryService.findById(id, user);
        return journalEntryService.findById(id, user);
    }

    @DeleteMapping("id/{journalEntryId}")
    @Operation(summary = "Delete your journal Entry")
    public ResponseEntity<?> deleteEntry(@PathVariable String journalEntryId) {
        ObjectId id = new ObjectId(journalEntryId);
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String name = authentication.getName();
        return journalEntryService.deleteEntry(id, name);
    }

    @PutMapping("id/{journalEntryId}")
    @Operation(summary = "Update your journal entry")
    public ResponseEntity<JournalEntry> updateEntry(@PathVariable String journalEntryId, @RequestBody JournalEntryDto newEntryData) {
        JournalEntry newEntry = new JournalEntry();
        newEntry.setTitle(newEntryData.getTitle());
        newEntry.setContent(newEntryData.getContent());
        newEntry.setSentiment(newEntryData.getSentiment());
        ObjectId id = new ObjectId(journalEntryId);
        return journalEntryService.updateEntry(id, newEntry);
    }
}

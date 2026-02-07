package com.saket.journalApp.service;

import com.saket.journalApp.entity.JournalEntry;
import com.saket.journalApp.entity.User;
import com.saket.journalApp.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class JournalEntryService {

    private static final Logger logger = LoggerFactory.getLogger(JournalEntryService.class);

    @Autowired
    JournalEntryRepository journalEntryRepository;

    @Autowired
    UserService userService;

    public List<JournalEntry> getAllJournalEntriesOfUser(String userName)
    {
        return journalEntryRepository.findAll();
    }

    @Transactional
    public void saveJournalEntry(JournalEntry journalEntry, String userName)
    {
        try
        {
            journalEntry.setDate(LocalDateTime.now());
            User user = userService.findByUserName(userName);
            JournalEntry saved = journalEntryRepository.save(journalEntry);
            user.getJournalEntries().add(saved);
            userService.saveUser(user);
        }
        catch (Exception e)
        {
            logger.error("Error Occured for {} : ",userName,e);
            throw new RuntimeException("An Error occured while saving the entry.",e);
        }
    }

    public JournalEntry getJournalEntryById(ObjectId id)
    {
        return journalEntryRepository.findById(id).orElse(null);
    }

    @Transactional
    public boolean deleteJournalEntryById(ObjectId id, String username)
    {
        boolean removed = false;
        try{
            User user = userService.findByUserName(username);
            removed = user.getJournalEntries().removeIf(e -> e.getId().equals(id));
            if(removed) {
                userService.saveUser(user);
                journalEntryRepository.deleteById(id);
            }
        }
        catch (Exception e)
        {
            System.out.println(e);
            throw new RuntimeException("An error occured while deleting entry: "+e);
        }

        return removed;
    }

    public boolean updateJournalEntryById(ObjectId id, String username, JournalEntry updatedEntry)
    {
        JournalEntry oldEntry = getJournalEntryById(id);
        if(oldEntry!=null) {
            oldEntry.setContent(updatedEntry.getContent()!=null && !updatedEntry.getContent().equals("")?updatedEntry.getContent() : oldEntry.getContent());
            oldEntry.setTitle(updatedEntry.getTitle()!=null && !updatedEntry.getTitle().equals("")?updatedEntry.getTitle() : oldEntry.getTitle());
            journalEntryRepository.save(oldEntry);
            return true;
        }

        return false;
    }

}

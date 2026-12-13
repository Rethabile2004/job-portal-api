package com.backend.jobportal.contact.service.imp;

import com.backend.jobportal.contact.service.IContactService;
import com.backend.jobportal.dto.ContactRequestDto;
import com.backend.jobportal.entity.Contact;
import com.backend.jobportal.repository.ContactRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class ContactServiceImp implements IContactService {
    private final ContactRepository repository;

    @Override
    public boolean saveContact(ContactRequestDto contactRequestDto) {
        boolean isSaved = false;
        Contact contact = repository.save(mapContact(contactRequestDto));
        System.out.println(contactRequestDto.email());
        System.out.println(contactRequestDto.email());
        if (contact != null && contact.getId() != null) {
            isSaved = true;
        }
        return isSaved;
    }
    private Contact mapContact(ContactRequestDto contactRequestDto){
        Contact contact = new Contact();
        BeanUtils.copyProperties(contactRequestDto, contact);
        contact.setCreatedAt(Instant.now());
        contact.setCreatedBy("System");
        contact.setStatus("NEW");
        return contact;
    }
}

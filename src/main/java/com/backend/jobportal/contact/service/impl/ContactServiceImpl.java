package com.backend.jobportal.contact.service.impl;

import com.backend.jobportal.constants.ApplicationConstants;
import com.backend.jobportal.contact.service.IContactService;
import com.backend.jobportal.dto.ContactRequestDto;
import com.backend.jobportal.dto.ContactResponseDto;
import com.backend.jobportal.entity.Contact;
import com.backend.jobportal.repository.ContactRepository;
import com.backend.jobportal.util.ApplicationUtility;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class ContactServiceImpl implements IContactService {
    private final ContactRepository repository;

    @Transactional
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

    @Override
    public List<ContactResponseDto> fetchNewContactMsgsWithSort(String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        List<Contact> contacts = repository.findContactsByStatus(
                ApplicationConstants.NEW_MESSAGE, sort);
        List<ContactResponseDto> responseDtos = contacts.stream()
                .map(this::transformToDto)
                .collect(Collectors.toList());
        return responseDtos;
    }

    @Override
    public List<ContactResponseDto> fetchNewContactMessages() {
        List<Contact> contacts =
                repository.findContactsByStatusOrderByCreatedAtAsc(ApplicationConstants.NEW_MESSAGE);
        return contacts.stream()
                .map(this::transformToDto)
                .toList();
    }

    private ContactResponseDto transformToDto(Contact contact) {
        return new ContactResponseDto(
                contact.getId(),
                contact.getName(),
                contact.getEmail(),
                contact.getUserType(),
                contact.getSubject(),
                contact.getMessage(),
                contact.getStatus(),
                contact.getCreatedAt()
        );
    }

    private Contact mapContact(ContactRequestDto contactRequestDto) {
        Contact contact = new Contact();
        BeanUtils.copyProperties(contactRequestDto, contact);
        contact.setCreatedAt(Instant.now());
        contact.setCreatedBy("System");
        contact.setStatus(ApplicationConstants.ACTIVE_STATUS);
        return contact;
    }

    public Page<ContactResponseDto> fetchNewContactMsgsWithPaginationAndSort(int pageNumber, int pageSize, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);
        Page<Contact> contactPage = repository.findContactsByStatus(ApplicationConstants.ACTIVE_STATUS, pageable);
        Page<ContactResponseDto> contactResponseDtos = contactPage.map(this::transformToDto);
        return contactResponseDtos;
    }

    @Override
    @Transactional
    public boolean closeContactMsg(Long id, String status) {
        int result = repository.updateStatusById(status,id, ApplicationUtility.getLoggedInUser());
       return result>0;
    }
}

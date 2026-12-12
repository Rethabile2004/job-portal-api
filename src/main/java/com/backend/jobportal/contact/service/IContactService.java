package com.backend.jobportal.contact.service;

import com.backend.jobportal.dto.ContactRequestDto;

public interface IContactService {
    boolean saveContact(ContactRequestDto contactRequestDto);
}

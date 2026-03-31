package com.support.service;

import com.support.model.Ticket;
import java.util.List;

public interface TicketService {

    Ticket save(Ticket ticket);

    List<Ticket> getAll();

    void delete(int id);

    Ticket getById(int id);
}
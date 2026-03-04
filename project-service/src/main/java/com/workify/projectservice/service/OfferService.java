package com.workify.projectservice.service;

import com.workify.projectservice.domains.Offer;

import java.util.List;

public interface OfferService {

    List<Offer> getAll();

    List<Offer> getByProject(Long projectId);

    Offer accept(Long id);

    Offer reject(Long id);

    Offer addOfferByProjectId(Long projectId, Long freelancerId, Offer offer);
}
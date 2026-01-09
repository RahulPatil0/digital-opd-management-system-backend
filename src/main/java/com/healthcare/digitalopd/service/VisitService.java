package com.healthcare.digitalopd.service;

import com.healthcare.digitalopd.entity.Visit;

public interface VisitService {

    Visit createVisit(Long patientId, Long doctorId);

}

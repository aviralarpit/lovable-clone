package com.arpit.projects.lovable_clone.service;

import com.arpit.projects.lovable_clone.dto.subscription.PlanResponse;
import com.arpit.projects.lovable_clone.dto.subscription.PlanResponse;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface PlanService {
     @Nullable List<PlanResponse> getAllActivePlans();
}

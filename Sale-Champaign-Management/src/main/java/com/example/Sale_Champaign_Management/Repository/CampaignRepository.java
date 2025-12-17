package com.example.Sale_Champaign_Management.Repository;

import com.example.Sale_Champaign_Management.Model.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CampaignRepository extends JpaRepository<Campaign,Integer> {
}

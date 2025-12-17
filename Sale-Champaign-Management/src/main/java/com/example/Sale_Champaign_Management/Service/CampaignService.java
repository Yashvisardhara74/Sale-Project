package com.example.Sale_Champaign_Management.Service;

import com.example.Sale_Champaign_Management.Model.Campaign;
import com.example.Sale_Champaign_Management.Model.ChampaignDiscount;
import com.example.Sale_Champaign_Management.Model.Product;
import com.example.Sale_Champaign_Management.Repository.CampaignDiscountRepository;
import com.example.Sale_Champaign_Management.Repository.CampaignRepository;
import com.example.Sale_Champaign_Management.Repository.PriceHistoryRepository;
import com.example.Sale_Champaign_Management.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class CampaignService {

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CampaignRepository campaignRepository;
    @Autowired
    private CampaignDiscountRepository campaignDiscountRepository;
    @Autowired
    private PriceHistoryRepository priceHistoryRepository;
    @Autowired
    private PriceHistoryService priceHistoryService;

    public Campaign createCampaign(Campaign campaign){
        Campaign savedCampaign = campaignRepository.save(campaign);

        LocalDate today = LocalDate.now();
        LocalDate start = campaign.getStartdate();
        LocalDate end = campaign.getEnddate();

        boolean isActive = !today.isBefore(start) && !today.isAfter(end);

        for (ChampaignDiscount d : campaign.getChampaignDiscounts()) {

            d.setCampaign(savedCampaign);

            Product p = productRepository.findById(
                    d.getProduct().getProd_id()
            ).orElse(null);

            if (p == null) continue;

            //Read old discount BEFORE changing anything
            int oldDiscount = p.getDiscount();     // existing discount
            int newDiscount = d.getDiscount();     // campaign discount
            int totalDiscount = oldDiscount + newDiscount; // ADD both

            // Apply only if campaign active
            if (isActive) {
                int mrp = p.getMrp();
                int finalPrice = mrp - (mrp * totalDiscount / 100);

                p.setCurrentprice(finalPrice);
                p.setDiscount(totalDiscount);   // ⭐ old + new
            }

            productRepository.save(p);
            campaignDiscountRepository.save(d);
            priceHistoryService.createHistory(p, savedCampaign);
        }
        return savedCampaign;
    }

    public Iterable<Campaign> getAllCampaigns() {
        return campaignRepository.findAll();
    }
}
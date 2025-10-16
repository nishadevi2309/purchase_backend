package com.example.purchase.purchaserequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/purchaserequests")
public class PurshaseRequestController {
    @Autowired
    PurchaseRequestRepository purchaseRequestRepository;

     @PostMapping("/createpurchasingrequest")
     public PurchaseRequest createPurchaseRequest(@RequestBody PurchaseRequest purchaseRequest) {

         return purchaseRequestRepository.save(purchaseRequest);

     }
     @PostMapping("/updatepurchasestatus/{id}/{status}")
        public PurchaseRequest updatePurchaseStatus(@RequestParam  Status status, @RequestParam Integer id) {
            PurchaseRequest existingRequest = purchaseRequestRepository.findById(id).get();
            existingRequest.setPrstatus(status.);
            return purchaseRequestRepository.save(purchaseRequest);

        }


}

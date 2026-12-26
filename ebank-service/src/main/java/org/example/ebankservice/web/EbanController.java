package org.example.ebankservice.web;

import lombok.AllArgsConstructor;
import org.example.ebankservice.entities.BankAccount;
import org.example.ebankservice.service.EbankService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@AllArgsConstructor
public class EbanController {
    private EbankService ebankService;

    @PreAuthorize("hasAuthority('CONSEILLER')")
    @GetMapping("/BankAccounts")
    public List<BankAccount> getAllBankAccounts(){
        return ebankService.getAllBankAccounts() ;   }




    @PreAuthorize("hasAuthority('CONSEILLER')")
    @GetMapping("/BankAccounts/{id}")
    public BankAccount getAllBankAccountByID(@PathVariable Long id ){
        return ebankService.getAllBankAccountByID(id);

    }

    @PreAuthorize("hasAuthority('CONSEILLER')")
    @PostMapping("/BankAccounts")
    public BankAccount save(@RequestBody BankAccount BankAccount){
        return ebankService.save(BankAccount.getIdclient(),BankAccount.getBalance(),BankAccount.getType());

    }
}

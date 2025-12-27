package com.examly.springapp.service;

import com.examly.springapp.model.AccountStatusLog;
import com.examly.springapp.repository.AccountStatusLogRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AccountStatusLogServiceImpl implements AccountStatusLogService {
    @Autowired
    private AccountStatusLogRepo accountStatusLogRepo;

    @Override
    public AccountStatusLog addLog(AccountStatusLog log) {
        return accountStatusLogRepo.save(log);
    }

    @Override
    public List<AccountStatusLog> getAllLogs() {
        return accountStatusLogRepo.findAll();
    }

    @Override
    public AccountStatusLog getLogById(Long id) {
        return accountStatusLogRepo.findById(id).orElse(null);
    }

    @Override
    public AccountStatusLog updateLog(Long id, AccountStatusLog log) {
        if (accountStatusLogRepo.existsById(id)) {
            log.setId(id);
            return accountStatusLogRepo.save(log);
        }
        return null;
    }

    @Override
    public void deleteLog(Long id) {
        accountStatusLogRepo.deleteById(id);
    }
}
package com.backtrade.service;

import com.backtrade.data.MemoryDataStore;
import com.backtrade.model.Portfolio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PortfolioService {
    @Autowired
    private MemoryDataStore dataStore;

    public Portfolio createPortfolio(String name, double initialCash) {
        Portfolio portfolio = new Portfolio(name, initialCash);
        dataStore.savePortfolio(portfolio);
        return portfolio;
    }

    public Portfolio getPortfolio(Long id) {
        return dataStore.getPortfolio(id);
    }
}

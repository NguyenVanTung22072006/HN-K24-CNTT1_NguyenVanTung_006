package com.example.hnk24cntt1_nguyenvantung_006.refactoring.strategy;

import java.util.List;

public class TransferStrategyFactory {

    private List<TransferStrategy>
            strategies;

    public TransferStrategyFactory(
            List<TransferStrategy>
                    strategies
    ) {

        this.strategies =
                strategies;
    }

    public TransferStrategy getStrategy(
            String type
    ) {

        return strategies
                .stream()

                .filter(
                        s ->
                                s.supports(type)
                )

                .findFirst()

                .orElseThrow(
                        () ->
                                new RuntimeException(
                                        "Transfer type unsupported"
                                )
                );
    }
}
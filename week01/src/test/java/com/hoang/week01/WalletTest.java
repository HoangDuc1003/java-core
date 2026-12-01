package com.hoang.week01;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

import static org.junit.jupiter.api.Assertions.*;

class WalletTest {

    private Wallet wallet;

    @BeforeEach
    void setUp() {
        wallet = new Wallet ("hoang");
    }

    @Test 
    @DisplayName("Nap tien hop le thi so du tang dung bang so nap")
    void deposit_validAmount_increasesBalance(){
        wallet.deposit(50000);
        assertEquals(50000, wallet.getBalance());
    }
    //todo 1
    @Test 
    @DisplayName("Rut dung bang so du thi so du bang 0")
    void withdraw_exactBalance_leave0(){
        wallet.deposit(50000);
        wallet.withdraw(50000);
        assertEquals(0, wallet.getBalance());
    }
    //todo 2
    @Test
    @DisplayName("Rut nhieu hon so du thi nem loi va du nguyen so du")
    void withdraw_moreThanBalance_throwsAndKeepsBalance() {
        // Arrange
        wallet.deposit(50_000);

        InsufficientBalanceException ex = assertThrows(
                InsufficientBalanceException.class,                    
                () -> wallet.withdraw(50001)              
        );

        
        assertEquals(50000, wallet.getBalance()); 
    }
}
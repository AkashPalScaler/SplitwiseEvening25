package com.scaler.splitwise;

import com.scaler.splitwise.Commands.CommandExecutor;
import com.scaler.splitwise.Commands.RegisterUser;
import com.scaler.splitwise.Commands.SettleUpGroup;
import com.scaler.splitwise.Controllers.SettleUpController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class SplitwiseApplication implements CommandLineRunner {

	@Autowired
	CommandExecutor commandExecutor;
	@Autowired
	SettleUpGroup settleUpGroup;
	@Autowired
	RegisterUser registerUser;

	public static void main(String[] args) {
		SpringApplication.run(SplitwiseApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Scanner scanner = new Scanner(System.in);
		commandExecutor.addCommand(settleUpGroup);
		commandExecutor.addCommand(registerUser);
		while(true){
			System.out.println("Please enter the command...Rehi");
			String input  = scanner.nextLine();
			String[] inputAr = input.split(" ");

			commandExecutor.execute(inputAr);
		}
	}
}

// Agenda:
// Going through the models - creating the tables
// Command Registry
// SettleUp Flow - (except for balanceMap -> expenses algo -> HW)
// Run our command executor
// DataGeneration

// Break till 10:16
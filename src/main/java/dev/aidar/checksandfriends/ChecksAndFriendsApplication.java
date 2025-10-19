package dev.aidar.checksandfriends;

import dev.aidar.checksandfriends.bot.ChecksAndFriendsBot;
import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.telegram.telegrambots.meta.TelegramBotsApi;

@SpringBootApplication
public class ChecksAndFriendsApplication {

	public static void main(String[] args) {
		Dotenv dotenv = Dotenv.load();
		dotenv.entries().forEach(entry ->
				System.setProperty(entry.getKey(), entry.getValue())
		);

		SpringApplication.run(ChecksAndFriendsApplication.class, args);
	}

	@Bean
	public CommandLineRunner initBot(ChecksAndFriendsBot bot, TelegramBotsApi api){
		return args -> api.registerBot(bot);
	}

}

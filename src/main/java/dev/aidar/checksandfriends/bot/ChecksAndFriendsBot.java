package dev.aidar.checksandfriends.bot;

import org.springframework.beans.factory.annotation.Value;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;


@Slf4j
@Component
public class ChecksAndFriendsBot extends TelegramLongPollingBot {

    private static final org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(ChecksAndFriendsBot.class);

    private String botUserName;
    private String botToken;

    public ChecksAndFriendsBot(@Value("${telegram.bot.username}") String botUserName,
                               @Value("${telegram.bot.token}") String botToken){
        this.botToken = botToken;
        this.botUserName = botUserName;

    }

    @Override
    public String getBotUsername() {
        return botUserName;
    }

    @Override
    public String getBotToken() {
        return botToken;
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String chatId = update.getMessage().getChatId().toString();
            String messageText = update.getMessage().getText();

            logger.info("Получено сообщение: {}", messageText);

            switch (messageText) {
                case "/start" -> sendText(chatId, "👋 Привет! Я бот *Checks & Friends*.\n" +
                        "Отправь фото чека — я помогу разделить расходы между участниками.");
                case "/help" -> sendText(chatId, "🧾 Команды:\n" +
                        "/start — начать работу с ботом\n" +
                        "/help — помощь и описание команд\n\n" +
                        "Скоро появится возможность загрузить чек и отметить потребителей.");
                default -> sendText(chatId, "❓ Неизвестная команда. Введите /help для списка команд.");
            }
        }
    }

    private void sendText(String chatId, String text) {
        SendMessage message = new SendMessage(chatId, text);
        message.enableMarkdown(true);
        try {
            execute(message);
        }catch (TelegramApiException e){
            logger.error("Ошибка при отправке сообщения: {}", e.getMessage());
        }

    }


}

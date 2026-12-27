package com.campushub.patterns.structural.adapter;

import com.campushub.domain.Channel;
import com.campushub.patterns.structural.adapter.NotificationPort.DeliveryReceipt;
import com.campushub.patterns.structural.adapter.NotificationPort.Notice;
import com.campushub.patterns.structural.adapter.SimulatedEmailProvider.EmailDraft;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class NotificationAdaptersTest {
    private final Notice notice = new Notice("mihnea@example.test", "+40712345678", "Confirmed", "See you there");

    @Test
    void emailAdapterSendsDraftAndReturnsTicketId() {
        var provider = new FakeEmailProvider();

        var receipt = new EmailAdapter(provider).deliver(notice);

        assertThat(provider.received).isEqualTo(new EmailDraft("mihnea@example.test", "Confirmed", "See you there"));
        assertThat(receipt).isEqualTo(new DeliveryReceipt(Channel.EMAIL, "ticket-7"));
    }

    @Test
    void smsAdapterSendsJoinedTextAndPrefixesReceipt() {
        var provider = new FakeSmsProvider();

        var receipt = new SmsAdapter(provider).deliver(notice);

        assertThat(provider.number).isEqualTo("+40712345678");
        assertThat(provider.text).isEqualTo("Confirmed: See you there");
        assertThat(receipt).isEqualTo(new DeliveryReceipt(Channel.SMS, "sms-42"));
    }

    private static class FakeEmailProvider extends SimulatedEmailProvider {
        EmailDraft received;

        @Override
        public EmailTicket submit(EmailDraft draft) {
            received = draft;
            return new EmailTicket("ticket-7");
        }
    }

    private static class FakeSmsProvider extends SimulatedSmsProvider {
        String number;
        String text;

        @Override
        public long push(String cellNumber, String message) {
            number = cellNumber;
            text = message;
            return 42;
        }
    }
}
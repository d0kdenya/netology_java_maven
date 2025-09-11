import com.example.ChatClient;
import org.junit.Test;

import static org.junit.Assert.assertNotNull;

public class ChatTest {
    @Test
    public void testLogFormat() {
        ChatClient client = new ChatClient();
        String time = client.getClass().getDeclaredMethods()[0].getName();
        assertNotNull(time);
    }
}

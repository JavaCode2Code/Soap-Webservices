package com.scjp.client.handler;

import org.apache.wss4j.common.ext.WSPasswordCallback;
import org.junit.jupiter.api.Test;

import javax.security.auth.callback.Callback;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PasswordCallbackHandlerTest {

    @Test
    void handlesUsernameAndDecryptionCallbacksTogether() throws Exception {
        WSPasswordCallback username = new WSPasswordCallback("sumuser", WSPasswordCallback.USERNAME_TOKEN);
        WSPasswordCallback decryption = new WSPasswordCallback("myclientkey", WSPasswordCallback.DECRYPT);

        new PasswordCallbackHandler().handle(new Callback[]{username, decryption});

        assertEquals("sumpass", username.getPassword());
        assertEquals("ckpass", decryption.getPassword());
    }
}

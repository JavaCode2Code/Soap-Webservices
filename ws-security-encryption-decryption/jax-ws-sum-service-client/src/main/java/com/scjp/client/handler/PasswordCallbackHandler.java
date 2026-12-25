package com.scjp.client.handler;

import org.apache.wss4j.common.ext.WSPasswordCallback;

import javax.security.auth.callback.Callback;
import javax.security.auth.callback.CallbackHandler;
import javax.security.auth.callback.UnsupportedCallbackException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class PasswordCallbackHandler implements CallbackHandler {

    Map<String, String> passwords = new HashMap<>();

    public PasswordCallbackHandler() {
        passwords.put("sumuser", "sumpass");
       // passwords.put("myclientkey", "ckpass");
        passwords.put("myclientkey", "cspass");
    }

    @Override
    public void handle(Callback[] callbacks) throws IOException, UnsupportedCallbackException {
        for (Callback callback : callbacks) {
            if (!(callback instanceof WSPasswordCallback pc)) {
                throw new UnsupportedCallbackException(callback);
            }
            String password = passwords.get(pc.getIdentifier());
            if (password == null) {
                throw new IOException("No password configured for identifier: " + pc.getIdentifier());
            }
            pc.setPassword(password);
        }

    }

}

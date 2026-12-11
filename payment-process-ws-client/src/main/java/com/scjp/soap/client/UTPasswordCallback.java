package com.scjp.soap.client;

import org.apache.wss4j.common.ext.WSPasswordCallback;

import javax.security.auth.callback.Callback;
import javax.security.auth.callback.CallbackHandler;
import javax.security.auth.callback.UnsupportedCallbackException;

public class UTPasswordCallback implements CallbackHandler {

    @Override
    public void handle(Callback[] callbacks)
            throws UnsupportedCallbackException {

        for (Callback callback : callbacks) {
            if (!(callback instanceof WSPasswordCallback passwordCallback)) {
                throw new UnsupportedCallbackException(callback);
            }

            if ("cxf".equals(passwordCallback.getIdentifier())) {
                passwordCallback.setPassword("cxf");
            }
        }
    }
}
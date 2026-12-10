package com.scjp.soap.wsdlfirstapp.config;


import org.apache.wss4j.common.ext.WSPasswordCallback;

import javax.security.auth.callback.Callback;
import javax.security.auth.callback.CallbackHandler;
import javax.security.auth.callback.UnsupportedCallbackException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class UTPasswordCallback implements CallbackHandler {

	private final Map<String, String> passwords = new HashMap<>();

	public UTPasswordCallback() {
		passwords.put("sateesh", "sateesh");
		passwords.put("cxf", "cxf");
	}

	@Override
	public void handle(Callback[] callbacks)
			throws IOException, UnsupportedCallbackException {

		for (Callback callback : callbacks) {
			WSPasswordCallback passwordCallback =
					(WSPasswordCallback) callback;
			String password =
					passwords.get(passwordCallback.getIdentifier());

			if (password != null) {
				passwordCallback.setPassword(password);
				return;
			}
		}
	}
}
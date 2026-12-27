package com.ylight.app.net;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.util.Collections;

import javax.net.ssl.SNIHostName;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/**
 * TLS socket factory for the HTTP/2 DoH client: the URL host stays the real
 * resolver host (and its certificate is checked normally), while the SNI
 * sent on the wire is a whitelisted decoy accepted by the mobile TSPU.
 */
final class DohSocketFactory extends SSLSocketFactory {

    private final SSLSocketFactory delegate;

    DohSocketFactory() {
        this.delegate = (SSLSocketFactory) SSLSocketFactory.getDefault();
    }

    /** SNI sent for a DoH host. */
    static String sniFor(String host) {
        if (DohBootstrapDns.YANDEX_HOST.equals(host)) {
            return "yandex.ru";
        }
        return FakeSni.DECOY;
    }

    @Override
    public String[] getDefaultCipherSuites() {
        return delegate.getDefaultCipherSuites();
    }

    @Override
    public String[] getSupportedCipherSuites() {
        return delegate.getSupportedCipherSuites();
    }

    @Override
    public Socket createSocket(Socket socket, String host, int port, boolean autoClose)
            throws IOException {
        SSLSocket ssl = (SSLSocket) delegate.createSocket(socket, host, port, autoClose);
        applyDecoy(ssl, host);
        return ssl;
    }

    @Override
    public Socket createSocket(String host, int port) throws IOException {
        SSLSocket ssl = (SSLSocket) delegate.createSocket(host, port);
        applyDecoy(ssl, host);
        return ssl;
    }

    @Override
    public Socket createSocket(String host, int port, InetAddress localHost, int localPort)
            throws IOException {
        SSLSocket ssl = (SSLSocket) delegate.createSocket(host, port, localHost, localPort);
        applyDecoy(ssl, host);
        return ssl;
    }

    @Override
    public Socket createSocket(InetAddress host, int port) throws IOException {
        return delegate.createSocket(host, port);
    }

    @Override
    public Socket createSocket(InetAddress address, int port, InetAddress localAddress,
                               int localPort) throws IOException {
        return delegate.createSocket(address, port, localAddress, localPort);
    }

    private static void applyDecoy(SSLSocket ssl, String host) {
        SSLParameters parameters = ssl.getSSLParameters();
        parameters.setServerNames(Collections.singletonList(
                new SNIHostName(sniFor(host))));
        ssl.setSSLParameters(parameters);
    }
}

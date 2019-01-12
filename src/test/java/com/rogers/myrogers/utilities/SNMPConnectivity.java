package com.rogers.myrogers.utilities;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelExec;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import org.junit.Assert;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.junit.Assert;

import java.io.InputStream;
import java.util.NoSuchElementException;

public class SNMPConnectivity {

    public static Logger logger = Logger.getLogger(SNMPConnectivity.class);

    public static Session OpenSSH (String sHostName, String sUserName, String sPassword) throws Exception, NoSuchElementException {
        Session session = null;
        try {
            java.util.Properties config = new java.util.Properties();
            config.put("StrictHostKeyChecking", "no");
            JSch jsch = new JSch();
            session = jsch.getSession(sUserName, sHostName, 22);
            session.setPassword(sPassword);
            session.setConfig(config);
            session.connect();
            System.out.println("Connected");
        } catch (Exception e) {
            logger.info("Open SSH encountered exceptions " +e.getMessage());
            Assert.fail("Open SSH encountered exceptions " +e.getMessage());
        }
        return session;
    }


    public static Channel ExecuteCommand (Session session, String sCommandToBeExecuted) throws Exception, NoSuchElementException {
        Channel channel = null;
        try {
            channel = session.openChannel("exec");
            ((ChannelExec) channel).setCommand(sCommandToBeExecuted);
            channel.setInputStream(null);
            ((ChannelExec) channel).setErrStream(System.err);

            InputStream in = channel.getInputStream();
            channel.connect();
            byte[] tmp = new byte[1024];
            int timeout = 0;
            while (true) {
                while (in.available() > 0) {
                    int i = in.read(tmp, 0, 1024);
                    if (i < 0) break;
                    System.out.print(new String(tmp, 0, i));
                }
                if (channel.isClosed() || timeout > 3) {
                    System.out.println("exit-status: " + channel.getExitStatus());
                    break;
                }
                try {
                    Thread.sleep(1000);
                    timeout = timeout + 1;
                } catch (Exception ee) {
                }
            }

        } catch (Exception e) {
            logger.info("Execute command SSH encountered exceptions " +e.getMessage());
            Assert.fail("Execute command SSH encountered exceptions " +e.getMessage());
        }
        return channel;
    }

    public static void CloseSSH (Session session, Channel channel) {
        try {
            channel.disconnect();
            session.disconnect();
        } catch (Exception e) {
            logger.info("Disconnect command for channel or session encountered exceptions " +e.getMessage());
            Assert.fail("Disconnect command for channel or session encountered exceptions " +e.getMessage());
        }
    }

}

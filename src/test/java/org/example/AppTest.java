package org.example;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;
import org.example.config.HibernateConfig;

/**
 * Unit test for simple App.
 */
public class AppTest
{
    public static void main( String[] args ) {
        HibernateConfig.getEntityManager();
    }
}

/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.apache.dolphinscheduler.plugin.datasource.api.datasource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Use MySQLDataSourceParamDTO extends BaseDataSourceParamDTO for test.
 */
public class BaseDataSourceParamDTOTest {

    private MySQLDataSourceParamDTO mockDataSourceParamDTO;

    @BeforeEach
    public void setUp() {
        mockDataSourceParamDTO = new MySQLDataSourceParamDTO();
    }

    @Test
    public void setHostByAddressTest1() {
        mockDataSourceParamDTO.setHostByAddress("jdbc:mysql://1.2.3.4:3306");
        assertEquals("1.2.3.4:3306", mockDataSourceParamDTO.getHost());
    }

    @Test
    public void setHostByAddressTest2() {
        mockDataSourceParamDTO.setHostByAddress("jdbc:mysql://1.2.3.4:3306/database");
        assertEquals("1.2.3.4:3306", mockDataSourceParamDTO.getHost());
    }

    @Test
    public void setHostByAddressTest3() {
        mockDataSourceParamDTO.setHostByAddress("jdbc:mysql://h1:3306,h2:3306,h3:3306");
        assertEquals("h1:3306,h2:3306,h3:3306", mockDataSourceParamDTO.getHost());
    }

    @Test
    public void setHostByAddressTest4() {
        Throwable exception = assertThrows(IllegalArgumentException.class,
                () -> mockDataSourceParamDTO.setHostByAddress("jdbc:mysql://h1"));
        assertEquals("host:port 'h1' illegal.", exception.getMessage());
    }

}

package com.example.airportcli;

import com.example.airportcli.model.*;
import com.example.airportcli.service.ApiClient;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ApiClientTest {
    
    @Mock
    private ApiClient apiClient;
    
    @Test
    void testGetCitiesWith
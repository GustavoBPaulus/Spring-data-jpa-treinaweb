package br.com.treinaweb.twprojects.core.services.http;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.HandlerMapping;

import java.util.Map;
import java.util.Optional;
@Service
@RequiredArgsConstructor
public class HttpServiceImpl implements HttpService {
   private final HttpServletRequest request;
   private final ObjectMapper objectMapper;

    @Override
    public <T> Optional<T> getPathVariable(String name, Class<T> type) {
        var attrs = request.getAttribute(HandlerMapping.URI_TEMPLATE_VARIABLES_ATTRIBUTE);
        var pathVariables = objectMapper.convertValue(attrs, new TypeReference<Map<String, String>>() {});
        var value = pathVariables.getOrDefault(name, null);
        if (value == null) {
            return Optional.empty();
        }

        return Optional.of(objectMapper.convertValue(value, type));
    }

}

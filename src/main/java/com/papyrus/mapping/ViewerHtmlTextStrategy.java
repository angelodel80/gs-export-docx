package com.papyrus.mapping;

import java.util.Set;
import org.springframework.stereotype.Component;

/**
 * Opt-in strategy for packages produced by CoPhiViewerExporter where
 * {@code <strong>} and {@code <sup>} mark bold and superscript runs.
 */
@Component
public class ViewerHtmlTextStrategy implements TextConversionStrategy {
    @Override
    public Set<String> names() { return Set.of("VIEWER_HTML"); }

    @Override
    public String convert(String language, String content) { return content; }

    @Override
    public boolean supportsInlineHtml() { return true; }
}

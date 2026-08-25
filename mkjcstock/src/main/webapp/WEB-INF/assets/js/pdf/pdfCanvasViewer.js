// ====================================================================
// GLOBAL INTERACTIVE PDF CANVAS VIEWER CORE MODULE (pdfCanvasViewer.js)
// ====================================================================

var activeCropperInstance = null; // Globally tracks active cropper handles state configurations

/**
 * Native PDF.js runtime function that converts raw application servlet response bytes 
 * directly into readable HTML5 Canvas grid pixels and binds Cropper.js capabilities.
 * 
 * @param {String} pdfServletUrl - Mapped absolute streaming source path URL.
 */
function renderInteractiveCropPdfCanvas(pdfServletUrl) {
    var targetCanvasElement = document.getElementById('pdfCanvas');
    var $statusLabel = $('#ocrStatusMsg');
    
    if (!targetCanvasElement) return;
    var canvasContextLayer = targetCanvasElement.getContext('2d');

    // 1. Destroy old cropper context elements on record transitions to clear system memory handles
    if (activeCropperInstance) {
        activeCropperInstance.destroy();
        activeCropperInstance = null;
    }

    if ($statusLabel.length) $statusLabel.text("Rendering document preview coordinates...");

    // 2. Stream byte nodes from application servlet via internal worker structures
    pdfjsLib.getDocument(pdfServletUrl).promise.then(function(pdfDocInstance) {
        return pdfDocInstance.getPage(1); // Pull out Page 1 context elements template references
    }).then(function(activePageFrame) {
        var layoutZoomViewportScale = 1.4; // 140% layout scaling matrix matching system specifications
        var computedViewportMatrix = activePageFrame.getViewport({ scale: layoutZoomViewportScale });
        
        // Match canvas physical boundary limits with real generated matrix coordinates
        targetCanvasElement.height = computedViewportMatrix.height;
        targetCanvasElement.width = computedViewportMatrix.width;

        var canvasRenderWorkflowParameters = {
            canvasContext: canvasContextLayer,
            viewport: computedViewportMatrix
        };

        // Paint background content directly into the native browser viewport layout view pane structure
        return activePageFrame.render(canvasRenderWorkflowParameters).promise;
    }).then(function() {
        
        // 3. Document painting complete! Initialize Cropper selection layer directly on top
        activeCropperInstance = new Cropper(targetCanvasElement, {
            viewMode: 1,
            autoCrop: false, // Forces manual mouse click-and-drag box creation cycles
            zoomable: false,
            movable: false,
            background: false
        });
        
        if ($statusLabel.length) $statusLabel.text("Workspace ready. Drag a box selection area over text.");
    }).catch(function(runtimeError) {
        console.error("PDF canvas compiling initialization trace error tracking anomaly log: ", runtimeError);
        if ($statusLabel.length) $statusLabel.text("Error rendering document view matrix layout layers.");
    });
}

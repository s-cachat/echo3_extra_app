module echo3.extras.app{
    requires echo3.app;
    requires echo3.webcontainer;
    requires java.logging;
    requires java.desktop;
    requires jfreechart;
    exports nextapp.echo.extras.app;
    exports nextapp.echo.extras.app.chart;
    exports nextapp.echo.extras.app.datagrid;
    exports nextapp.echo.extras.app.event;
    exports nextapp.echo.extras.app.layout;
    exports nextapp.echo.extras.app.menu;
    exports nextapp.echo.extras.app.richtext;
    exports nextapp.echo.extras.app.tree;
    exports nextapp.echo.extras.app.viewer;
    exports nextapp.echo.extras.app.serial.property;
}

const report = require('multiple-cucumber-html-reporter');
var today = new Date(); var dd = today. getDate(); var mm = today

report.generate({
    //jsonDir: './src/test/resources/report/', //cambiar la ruta
    jsonDir: "target/cucumber-report", //cambiar la ruta
   // reportPath: './src/test/resources/report/',
   reportPath: './target/report/',
    openReportInBrowser:true,
    metadata:{
        browser: {
            name: 'chrome',
            version: '94.0.4606.81 '
        },
        device: 'Local test machine',
        platform: {
            name: 'windows',
            version: '10'
        }
    },
    customData: {
        title: 'Run info',
        data: [
            {label: 'Project', value: 'Custom project'},
            {label: 'Release', value: '1.2.3'},
            {label: 'Cycle', value: 'B11221.34321'},
            {label: 'Execution Start Time', value: today},
            {label: 'Execution End Time', value: today}
        ]
    }
});
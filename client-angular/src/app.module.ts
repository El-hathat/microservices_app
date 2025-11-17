import { HttpClientModule } from '@angular/common/http';
import {bootstrapApplication} from '@angular/platform-browser';
import {importProvidersFrom} from '@angular/core';
import {App} from './app/app';

bootstrapApplication(App, {
  providers: [importProvidersFrom(HttpClientModule)]
});

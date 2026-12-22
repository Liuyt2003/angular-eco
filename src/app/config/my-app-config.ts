
import { OktaAuth } from '@okta/okta-auth-js';

const myAppConfig = {
  oidc: {
    issuer: 'https://YOUR_OKTA_DOMAIN/oauth2/default',
    clientId: 'YOUR_OKTA_SPA_CLIENT_ID',
    redirectUri:  'https://localhost:4200/login/callback',
    scopes: ['openid', 'profile', 'email']
  }
};

export default myAppConfig;

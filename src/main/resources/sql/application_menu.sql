USE di;

INSERT INTO ApplicationMenu (id, veAppId, appKey, appLabelKey, appContext, appUrl, parentId, displayOrder, displayZone, displayOnMenu, linkTarget, urlFaq, appDescriptionKey, sameUrlLang, keycloak)
VALUES(999, 0, 'modsi-showcase-backoffice', 'bo_showcase_backoffice_app_name', '/modsi-showcase-backoffice', '§?secureBaseUrl?§/modsi-showcase-backoffice/?locale=§?lang?§', 0, 0, 'BACKOFFICE', 0, NULL, 'bo_url_faq_rfq', NULL, 1, 1);

INSERT INTO ApplicationMenuByUserType (id, appMenuId, userType) VALUES(999, 999, 'INTERNAL');

INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, -16, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, -15, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, -14, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, -13, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, -12, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, -11, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, -10, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, -9, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, -8, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, -8, 1);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, -7, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, -6, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, -5, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, -4, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, -3, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, -2, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, -1, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, 0, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, 1, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, 2, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, 3, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, 4, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, 5, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, 6, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, 7, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, 8, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, 8, 1);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, 9, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, 10, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, 11, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, 12, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, 13, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, 14, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, 15, 0);
INSERT INTO APP_FT_CustomerAuthorization (applicationMenuByUserTypeId, comStatusId, noPayment) VALUES(999, 16, 0);

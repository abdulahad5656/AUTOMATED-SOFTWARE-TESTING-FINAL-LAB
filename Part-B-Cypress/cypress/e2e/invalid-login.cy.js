describe('Invalid Login Test', () => {

    it('Should show an error for incorrect password', () => {

        cy.visit('https://www.saucedemo.com/');

        cy.get('#user-name').type('standard_user');
        cy.get('#password').type('wrong_password');
        cy.get('#login-button').click();

        cy.get('[data-test="error"]')
            .should('be.visible')
            .and('contain.text', 'Username and password do not match');

    });

});
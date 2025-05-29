// server/presenter.js
const UserViewModel = require('./userViewModel');

class UserPresenter {
    presentUser(responseModel) {
        const user = responseModel.user;
        const formattedName = user.firstName + ' ' + user.lastName.toUpperCase();
        const statusMessage = user.isActive ? 'Active' : 'Inactive';
        const isLabelEnabled = user.isActive;
        const labelText = user.isActive ? 'Label is Enabled' : 'Label is Disabled';

        const displayData = {
            fullName: formattedName,
            status: statusMessage,
            isLabelEnabled: isLabelEnabled,
            labelText: labelText
        };
        return new UserViewModel(displayData);
    }
}

module.exports = UserPresenter;
import { createSlice, PayloadAction } from "@reduxjs/toolkit";

interface UserState {
  token: string | null;
  id: number | null;
  email: string | null;
  username: string | null;
}

const initialState: UserState = {
  token: null,
  id: null,
  email: null,
  username: null,
};

const userSlice = createSlice({
  name: "user",
  initialState,
  reducers: {
    loginSuccess: (
      state,
      action: PayloadAction<{
        token: string;
        id: number;
        email: string;
        username: string;
      }>
      ) => {
          state.token = action.payload.token;
          state.id = action.payload.id;
          state.email = action.payload.email;
          state.username = action.payload.username;
      },
    logout: (state) => {
      state.token = null;
      state.id = null;
      state.email = null;
      state.username = null;
    },
  },
});

export const { loginSuccess, logout } = userSlice.actions;
export default userSlice.reducer;

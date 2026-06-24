import { apiPost } from "./client";

export type TravelType = "TOURISM" | "BUSINESS" | "STUDY" | "WORKING_HOLIDAY";
export type Companion = "ALONE" | "WITH_OTHERS";

export interface OnboardingData {
  country: string;
  departureDate: string;
  returnDate: string;
  travelType: TravelType;
  companion: Companion;
}

export async function submitOnboarding(data: OnboardingData) {
  return apiPost("/onboarding", data);
}

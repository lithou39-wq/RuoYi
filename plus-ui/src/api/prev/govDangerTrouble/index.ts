import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { GovDangerTroubleVO, GovDangerTroubleForm, GovDangerTroubleQuery } from '@/api/prev/govDangerTrouble/types';

/**
 * 查询专项检查隐患信息列表
 * @param query
 * @returns {*}
 */

export const listGovDangerTrouble = (query?: GovDangerTroubleQuery): AxiosPromise<GovDangerTroubleVO[]> => {
  return request({
    url: '/prev/govDangerTrouble/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询专项检查隐患信息详细
 * @param id
 */
export const getGovDangerTrouble = (id: string | number): AxiosPromise<GovDangerTroubleVO> => {
  return request({
    url: '/prev/govDangerTrouble/' + id,
    method: 'get'
  });
};

/**
 * 新增专项检查隐患信息
 * @param data
 */
export const addGovDangerTrouble = (data: GovDangerTroubleForm) => {
  return request({
    url: '/prev/govDangerTrouble',
    method: 'post',
    data: data
  });
};

/**
 * 修改专项检查隐患信息
 * @param data
 */
export const updateGovDangerTrouble = (data: GovDangerTroubleForm) => {
  return request({
    url: '/prev/govDangerTrouble',
    method: 'put',
    data: data
  });
};

/**
 * 删除专项检查隐患信息
 * @param id
 */
export const delGovDangerTrouble = (id: string | number | Array<string | number>) => {
  return request({
    url: '/prev/govDangerTrouble/' + id,
    method: 'delete'
  });
};
